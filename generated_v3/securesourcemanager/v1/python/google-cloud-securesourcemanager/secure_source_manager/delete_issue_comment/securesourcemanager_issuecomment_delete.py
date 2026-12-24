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

# [START securesourcemanager_v1_securesourcemanager_issuecomment_delete]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def delete_issue_comment(
    location_id: str,
    repository_id: str,
    issue_id: str,
    issue_comment_id: str,
    project_id: str,
) -> None:
    """Deletes an issue comment in a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        repository_id: ID of the Repository (for example, 'example-repository-id')
        issue_id: ID of the Issue (for example, 'example-issue-id')
        issue_comment_id: The server-generated ID of the issue comment to delete.
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/issues/{issue_id}/"
        f"issueComments/{issue_comment_id}"
    )

    request = securesourcemanager_v1.DeleteIssueCommentRequest(name=name)

    try:
        operation = client.delete_issue_comment(request=request)
        print(f"Waiting for deletion operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Deleted issue comment: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete issue comment "
            f"(project_id={project_id}, location_id={location_id}, "
            f"repository_id={repository_id}, issue_id={issue_id}, "
            f"issue_comment_id={issue_comment_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END securesourcemanager_v1_securesourcemanager_issuecomment_delete]