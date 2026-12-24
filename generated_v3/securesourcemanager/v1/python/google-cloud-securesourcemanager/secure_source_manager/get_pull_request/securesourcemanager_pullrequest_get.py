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

# [START securesourcemanager_v1_securesourcemanager_pullrequest_get]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def get_pull_request(
    project_id: str, location_id: str, repository_id: str, pull_request_id: str
) -> None:
    """Retrieves a pull request from a Secure Source Manager repository.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        repository_id: Caller-chosen ID of the repository, consisting of 4 to 63 lowercase alphanumeric characters or hyphens (for example, 'example-repo').
        pull_request_id: Server-generated identifier of the pull request (for example, '1'). Obtain this value from a CreatePullRequest response or ListPullRequests.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}/pullRequests/{pull_request_id}"

    try:
        response = client.get_pull_request(name=name)
        print(f"Retrieved pull request: {response.name}")
        print(f"Title: {response.title}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get pull request '{pull_request_id}' in repository '{repository_id}' (project '{project_id}', location '{location_id}'): {error}",
            file=sys.stderr,
        )
        raise


# [END securesourcemanager_v1_securesourcemanager_pullrequest_get]