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

# [START tpu_v2_tpu_queuedresources_list]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2


def list_queued_resources(project_id: str, location_id: str) -> None:
    """Lists Cloud TPU queued resources in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or zone) where the TPU
            queued resources reside.
    """
    client = tpu_v2.TpuClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = tpu_v2.ListQueuedResourcesRequest(parent=parent)
        response = client.list_queued_resources(request=request)

        resource_found = False
        for queued_resource in response:
            print(f"Queued resource name: {queued_resource.name}")
            resource_found = True

        if not resource_found:
            print(f"No queued resources found in {parent}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the project and location exist and are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListQueuedResources request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END tpu_v2_tpu_queuedresources_list]