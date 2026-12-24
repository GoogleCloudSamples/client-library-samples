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

# [START run_v2_instances_start_instance]
import sys

import google.api_core.exceptions
from google.cloud import run_v2

client = run_v2.InstancesClient()


def start_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Starts a Cloud Run instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Cloud Run instance is located.
        instance_id: The identifier of the Cloud Run instance to start.
    """
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    try:
        operation = client.start_instance(name=name)
        response = operation.result()
        print(f"Instance started: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: StartInstance request failed for instance {instance_id} "
            f"in location {location_id} of project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END run_v2_instances_start_instance]