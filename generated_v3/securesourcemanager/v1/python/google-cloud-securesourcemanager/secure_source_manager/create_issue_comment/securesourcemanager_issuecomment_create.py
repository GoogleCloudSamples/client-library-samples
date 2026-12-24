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

# [START securesourcemanager_v1_securesourcemanager_issuecomment_create]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def create_issue_comment(
    location_id: str, repository_id: str, issue_id: str, project_id: str
) -> None:
    """Creates a comment on an issue in Secure Source Manager.

    Args:
        location_id: The Google Cloud region where the Secure Source Manager repository and issue reside (for example, 'us-central1').
        repository_id: The caller-chosen ID of the repository containing the issue.
        issue_id: The server-generated ID of the issue to which the comment is being added.
        project_id: The Google Cloud project ID.
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options=client_options
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/issues/{issue_id}"
    )

    issue_comment = securesourcemanager_v1.IssueComment(
        body="This is an issue comment.",
    )

    try:
        operation = client.create_issue_comment(
            parent=parent,
            issue_comment=issue_comment,
        )
        # CreateIssueComment is a long-running operation; wait for resolution
        response = operation.result()
        print(f"Created issue comment: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create issue comment in project={project_id}, "
            f"location={location_id}, repository={repository_id}, issue={issue_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_issuecomment_create]