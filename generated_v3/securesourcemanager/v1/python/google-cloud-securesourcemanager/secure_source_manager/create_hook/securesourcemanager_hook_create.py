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

# [START securesourcemanager_v1_securesourcemanager_hook_create]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def create_hook(
    location_id: str, repository_id: str, hook_id: str, project_id: str
) -> None:
    """Create a hook in a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the repository is located (for
          example, 'us-central1').
        repository_id: The ID of the existing repository where the hook is created
          (for example, 'example-repo').
        hook_id: The caller-chosen ID for the hook to create (for example,
          'example-hook'). Must be 1 to 63 characters consisting of lowercase
          letters, numbers, and hyphens, starting with a letter and ending with a
          letter or number.
        project_id: The Google Cloud project ID.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )
    hook = securesourcemanager_v1.Hook(
        target_uri="https://example.com/webhook",
        events=[securesourcemanager_v1.Hook.HookEventType.PUSH],
    )

    try:
        operation = client.create_hook(
            parent=parent,
            hook_id=hook_id,
            hook=hook,
        )
        response = operation.result()
        print(f"Created hook: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create hook {hook_id} in repository {repository_id} "
            f"(project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_hook_create]