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

# [START securesourcemanager_v1_securesourcemanager_hooks_list]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def list_hooks(project_id: str, location_id: str, repository_id: str) -> None:
    """Lists webhooks for a repository in Secure Source Manager.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the repository.
        repository_id: The identifier of the repository whose hooks are listed.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    request = securesourcemanager_v1.ListHooksRequest(
        parent=parent,
    )

    try:
        response = client.list_hooks(request=request)
        for hook in response:
            print(f"Hook name: {hook.name}")
            print(f"Create time: {hook.create_time}")
            print(f"Target URI: {hook.target_uri}")
            print(f"UID: {hook.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list hooks for project={project_id}, "
            f"location={location_id}, repository={repository_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_hooks_list]