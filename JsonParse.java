import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class JsonParse {
    

    public static List<String> parse(String json) {
        List<String> activities = new ArrayList<>();
        JSONArray events = new JSONArray(json);

        for (int i = 0; i < events.length(); i++) {
            JSONObject event = events.getJSONObject(i);
            String repo = event.getJSONObject("repo").getString("name");
            JSONObject payload = event.optJSONObject("payload");
            if (payload == null) {
                payload = new JSONObject();
            }

            activities.add(describeEvent(event.getString("type"), repo, payload));
        }

        return activities;
    }

    private static String describeEvent(String type, String repo, JSONObject payload) {
        switch (type) {
            case "PushEvent":
                int commitCount = payload.optInt("size", -1);
                if (commitCount < 0) {
                    JSONArray commits = payload.optJSONArray("commits");
                    commitCount = commits == null ? 0 : commits.length();
                }
                String commitLabel = commitCount == 1 ? " commit" : " commits";
                return "Pushed " + commitCount + commitLabel + " to " + repo;
            case "IssuesEvent":
                String issueAction = payload.optString("action");
                if ("opened".equals(issueAction)) {
                    return "Opened a new issue in " + repo;
                }
                if ("closed".equals(issueAction)) {
                    return "Closed an issue in " + repo;
                }
                return "Updated an issue in " + repo;
            case "WatchEvent":
                return "Starred " + repo;
            case "ForkEvent":
                return "Forked " + repo;
            case "CreateEvent":
                String refType = payload.optString("ref_type", "branch");
                return "Created a " + refType + " in " + repo;
            case "DeleteEvent":
                return "Deleted a " + payload.optString("ref_type", "branch") + " in " + repo;
            case "IssueCommentEvent":
                return "Commented on an issue in " + repo;
            case "PullRequestEvent":
                String pullRequestAction = payload.optString("action");
                if ("opened".equals(pullRequestAction)) {
                    return "Opened a pull request in " + repo;
                }
                if ("closed".equals(pullRequestAction)) {
                    JSONObject pullRequest = payload.optJSONObject("pull_request");
                    if (pullRequest != null && pullRequest.optBoolean("merged")) {
                        return "Merged a pull request in " + repo;
                    }
                    return "Closed a pull request in " + repo;
                }
                return "Updated a pull request in " + repo;
            default:
                return "Activity in " + repo;
        }
    }

}