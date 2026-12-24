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

# [START lustre_v1_lustre_instance_get]
import sys

import google.api_core.exceptions
from google.cloud import lustre_v1

client = lustre_v1.LustreClient(transport="rest")


def get_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Retrieve details of an existing Managed Lustre instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project').
        location_id: The Google Cloud location (zone) where the Managed Lustre
            instance is located (for example, 'us-central1-a').
        instance_id: The identifier of the Managed Lustre instance (for example,
            'example-instance').
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    try:
        response = client.get_instance(name=name)
        print(f"Retrieved instance: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Capacity GiB: {response.capacity_gib}")
        print(f"Filesystem: {response.filesystem}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve Lustre instance project_id={project_id} "
            f"location_id={location_id} instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END lustre_v1_lustre_instance_get]