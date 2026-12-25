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

# [START securesourcemanager_v1_securesourcemanager_hook_get]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1

client = securesourcemanager_v1.SecureSourceManagerClient(transport="rest")


def get_hook(
    location_id: str, repository_id: str, hook_id: str, project_id: str
) -> None:
    """Retrieves a webhook from a Secure Source Manager repository.

    Args:
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        repository_id: ID of the Repository (for example,
          'example-repository-id').
        hook_id: ID of the Hook (for example, 'example-hook-id').
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/hooks/{hook_id}"
    )

    try:
        response = client.get_hook(name=name)
        print(f"Hook retrieved: {response.name}")
        print(f"Target URI: {response.target_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve hook {hook_id} in repository "
            f"{repository_id}, location {location_id}, project {project_id}: "
            f"{error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_hook_get]