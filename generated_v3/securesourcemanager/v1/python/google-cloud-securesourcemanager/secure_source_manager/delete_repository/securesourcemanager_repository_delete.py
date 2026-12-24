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

# [START securesourcemanager_v1_securesourcemanager_repository_delete]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def delete_repository(location_id: str, project_id: str, repository_id: str) -> None:
    """Deletes a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        project_id: The Google Cloud project ID.
        repository_id: The ID of the repository to delete (for example, 'example-repository-id').
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"

    request = securesourcemanager_v1.DeleteRepositoryRequest(
        name=name,
    )

    try:
        # DeleteRepository initiates a long-running operation.
        operation = client.delete_repository(request=request)
        operation.result()
        print(f"Deleted repository: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete repository {repository_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_repository_delete]