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

# [START securesourcemanager_v1_securesourcemanager_hook_update]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1
from google.protobuf import field_mask_pb2


def update_hook(
    project_id: str, location_id: str, repository_id: str, hook_id: str
) -> None:
    """Updates a repository hook in Secure Source Manager.

    Args:
        project_id: The Google Cloud project ID hosting the repository.
        location_id: The Google Cloud region hosting the repository.
        repository_id: The ID of the repository containing the hook.
        hook_id: The ID of the hook to update.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    hook_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/hooks/{hook_id}"
    )

    hook = securesourcemanager_v1.Hook(
        name=hook_name,
        disabled=True,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["disabled"])

    try:
        operation = client.update_hook(hook=hook, update_mask=update_mask)
        response = operation.result()
        print(f"Hook Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Disabled: {response.disabled}")
        print(f"Target URI: {response.target_uri}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update hook {hook_id} in repository {repository_id} "
            f"(project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_hook_update]