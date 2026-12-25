# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START securesourcemanager_v1_securesourcemanager_pullrequestcomments_batchcreate]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def batch_create_pull_request_comments(
    location_id: str,
    repository_id: str,
    pull_request_id: str,
    project_id: str,
) -> None:
    """Creates multiple comments on a pull request in a single batch operation.

    Args:
        location_id: The Google Cloud region hosting the repository (for
          example, 'us-central1').
        repository_id: The identifier of the repository hosting the pull
          request.
        pull_request_id: The server-generated identifier of the pull request.
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/pullRequests/{pull_request_id}"
    )

    comment = securesourcemanager_v1.PullRequestComment(
        review=securesourcemanager_v1.PullRequestComment.Review(
            action_type=securesourcemanager_v1.PullRequestComment.Review.ActionType.COMMENT,
            body="Reviewed and looks good.",
        )
    )

    requests = [
        securesourcemanager_v1.CreatePullRequestCommentRequest(
            parent=parent,
            pull_request_comment=comment,
        )
    ]

    try:
        operation = client.batch_create_pull_request_comments(
            parent=parent,
            requests=requests,
        )
        response = operation.result()
        for created_comment in response.pull_request_comments:
            print(f"Comment Name: {created_comment.name}")
            print(f"Create Time: {created_comment.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to batch create pull request comments for "
            f"project_id={project_id}, location={location_id}, "
            f"repository_id={repository_id}, pull_request_id={pull_request_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END securesourcemanager_v1_securesourcemanager_pullrequestcomments_batchcreate]