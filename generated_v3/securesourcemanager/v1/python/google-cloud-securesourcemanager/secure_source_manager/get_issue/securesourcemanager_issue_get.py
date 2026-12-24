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

# [START securesourcemanager_v1_securesourcemanager_issue_get]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def get_issue(
    project_id: str, location_id: str, repository_id: str, issue_id: str
) -> None:
    """Retrieves an issue from a Secure Source Manager repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Secure Source Manager repository is hosted (for example, 'us-central1').
        repository_id: The caller-specified ID of the repository containing the issue.
        issue_id: The server-generated ID of the issue to retrieve.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}/issues/{issue_id}"

    try:
        response = client.get_issue(name=name)
        print(f"Issue ID: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"Title: {response.title}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to get issue {issue_id} in repository {repository_id} "
            f"(project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_issue_get]