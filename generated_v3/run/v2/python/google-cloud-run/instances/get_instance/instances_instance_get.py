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

# [START run_v2_instances_instance_get]
import sys

import google.api_core.exceptions
from google.cloud import run_v2

client = run_v2.InstancesClient()


def get_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Use the get_instance method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the instance is hosted.
        instance_id: The identifier of the Cloud Run instance. Can be user-provided at creation or server-generated. Must begin with a letter, cannot end with a hyphen, and must contain fewer than 50 characters.
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    try:
        request = run_v2.GetInstanceRequest(name=name)
        response = client.get_instance(request=request)
        print(f"Retrieved instance: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetInstance request failed for instance {instance_id} in location {location_id} of project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END run_v2_instances_instance_get]