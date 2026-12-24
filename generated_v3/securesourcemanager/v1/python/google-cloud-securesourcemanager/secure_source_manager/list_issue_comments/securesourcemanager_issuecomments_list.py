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

# [START securesourcemanager_v1_securesourcemanager_issuecomments_list]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def list_issue_comments(
    location_id: str, repository_id: str, issue_id: str, project_id: str
) -> None:
    """Lists comments on an issue in Secure Source Manager.

    Args:
        location_id: The Google Cloud region where the Secure Source Manager
          instance is deployed (for example, 'us-central1').
        repository_id: The ID of the repository (for example, 'example-repo').
        issue_id: The server-generated ID of the issue (for example, '1').
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": (
                f"securesourcemanager.{location_id}.rep.googleapis.com"
            )
        }
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/repositories/{repository_id}/issues/{issue_id}"
    )

    request = securesourcemanager_v1.ListIssueCommentsRequest(
        parent=parent,
    )

    try:
        response = client.list_issue_comments(request=request)
        for comment in response:
            print(f"Comment name: {comment.name}")
            print(f"Comment body: {comment.body}")
            if comment.create_time:
                print(f"Create time: {comment.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list issue comments for project={project_id} "
            f"location={location_id} repository={repository_id} "
            f"issue={issue_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_issuecomments_list]