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

# [START securesourcemanager_v1_securesourcemanager_hook_delete]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def delete_hook(
    location_id: str, repository_id: str, hook_id: str, project_id: str
) -> None:
    """Delete a hook from a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the service and repository are located (for example, 'us-central1').
        repository_id: The caller-chosen ID of the repository hosting the hook.
        hook_id: The caller-chosen ID of the hook to delete.
        project_id: The ID of the Google Cloud project hosting the repository and hook.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/hooks/{hook_id}"
    )

    try:
        operation = client.delete_hook(name=name)
        operation.result()
        print(f"Hook deleted successfully: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete hook {hook_id} in repository {repository_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_hook_delete]