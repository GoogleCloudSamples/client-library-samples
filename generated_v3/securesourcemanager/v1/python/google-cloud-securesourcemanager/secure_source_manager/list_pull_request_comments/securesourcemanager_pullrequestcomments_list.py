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

# [START securesourcemanager_v1_securesourcemanager_pullrequestcomments_list]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1

client = securesourcemanager_v1.SecureSourceManagerClient(transport="rest")


def list_pull_request_comments(
    location_id: str, repository_id: str, pull_request_id: str, project_id: str
) -> None:
    """Lists comments on a pull request in Secure Source Manager.

    Args:
        location_id: The Google Cloud region where the Secure Source Manager
          repository is hosted (for example, 'us-central1').
        repository_id: The caller-chosen ID of the repository (for example,
          'example-repo').
        pull_request_id: The server-generated ID of the pull request (for example,
          '1'). Obtain from a PullRequest resource name or a ListPullRequests
          response.
        project_id: The Google Cloud project ID.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/pullRequests/{pull_request_id}"
    )

    request = securesourcemanager_v1.ListPullRequestCommentsRequest(
        parent=parent,
    )

    try:
        response = client.list_pull_request_comments(request=request)
        for comment in response:
            print(f"Comment name: {comment.name}")
            if comment.comment.body:
                print(f"Comment body: {comment.comment.body}")
            elif comment.review.body:
                print(f"Review body: {comment.review.body}")
            elif comment.code.body:
                print(f"Code comment body: {comment.code.body}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list pull request comments for project_id={project_id}, "
            f"location_id={location_id}, repository_id={repository_id}, "
            f"pull_request_id={pull_request_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END securesourcemanager_v1_securesourcemanager_pullrequestcomments_list]