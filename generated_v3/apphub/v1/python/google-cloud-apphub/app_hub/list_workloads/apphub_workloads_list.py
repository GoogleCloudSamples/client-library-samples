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

# [START apphub_v1_apphub_workloads_list]
import sys

import google.api_core.exceptions
from google.cloud import apphub_v1


def list_workloads(project_id: str, location_id: str, application_id: str) -> None:
    """Lists workloads in an Application.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the application is hosted
          (for example, 'global' or 'us-central1').
        application_id: The identifier of the Application.
    """
    client = apphub_v1.AppHubClient()

    parent = f"projects/{project_id}/locations/{location_id}/applications/{application_id}"

    try:
        response = client.list_workloads(parent=parent)
        workload_count = 0
        for workload in response:
            print(f"Workload name: {workload.name}")
            workload_count += 1

        if workload_count == 0:
            print(f"No workloads found in application: {application_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListWorkloads request failed for application {application_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END apphub_v1_apphub_workloads_list]