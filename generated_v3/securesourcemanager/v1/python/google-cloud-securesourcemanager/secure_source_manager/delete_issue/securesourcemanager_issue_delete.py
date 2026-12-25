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

# [START securesourcemanager_v1_securesourcemanager_issue_delete]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def delete_issue(
    location_id: str, repository_id: str, issue_id: str, project_id: str
) -> None:
    """Deletes an issue in Secure Source Manager.

    Args:
        location_id: The Google Cloud region where the Secure Source Manager
          instance is located (for example, 'us-central1').
        repository_id: The caller-chosen identifier of the repository (for
          example, 'example-repository-id').
        issue_id: The server-generated ID of the issue to delete (for example,
          '1').
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}/issues/{issue_id}"

    request = securesourcemanager_v1.DeleteIssueRequest(
        name=name,
    )

    try:
        operation = client.delete_issue(request=request)
        print("Waiting for issue deletion to complete...")
        operation.result()
        print(f"Deleted issue: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete issue {issue_id} in repository {repository_id} "
            f"(project_id={project_id}, location_id={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_issue_delete]