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

# [START composer_v1_environments_workloads_list]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1


def list_workloads(project_id: str, location_id: str, environment_id: str) -> None:
    """List workloads in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        environment_id: ID of the Environment (for example, 'example-environment-id')
    """
    client = service_v1.EnvironmentsClient()
    parent = f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"

    try:
        request = service_v1.ListWorkloadsRequest(parent=parent)
        response = client.list_workloads(request=request)

        for workload in response:
            print(f"Workload: {workload.name}")
            print(f"Type: {workload.type_.name}")
            print(f"State: {workload.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list workloads for project_id={project_id}, "
            f"location_id={location_id}, environment_id={environment_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_workloads_list]