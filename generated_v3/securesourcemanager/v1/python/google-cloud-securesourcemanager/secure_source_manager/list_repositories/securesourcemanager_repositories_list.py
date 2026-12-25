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

# [START securesourcemanager_v1_securesourcemanager_repositories_list]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1

client = securesourcemanager_v1.SecureSourceManagerClient(transport="rest")


def list_repositories(project_id: str, location_id: str, instance_id: str) -> None:
    """Lists repositories in a Secure Source Manager instance.

    Args:
        project_id: The Google Cloud project ID hosting the resources.
        location_id: The Google Cloud region where the instance is deployed (for example, 'us-central1').
        instance_id: The ID of the Secure Source Manager instance.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    instance = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    request = securesourcemanager_v1.ListRepositoriesRequest(
        parent=parent,
        instance=instance,
    )

    try:
        page_result = client.list_repositories(request=request)
        for repository in page_result:
            print(f"Repository: {repository.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list repositories for project={project_id}, "
            f"location={location_id}, instance={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_repositories_list]