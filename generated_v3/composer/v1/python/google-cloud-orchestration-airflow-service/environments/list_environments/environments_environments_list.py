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

# [START composer_v1_environments_environments_list]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def list_environments(project_id: str, location_id: str) -> None:
    """List Cloud Composer environments in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, "us-central1").
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = service_v1.ListEnvironmentsRequest(parent=parent)

    try:
        response = client.list_environments(request=request)
        for environment in response:
            print(f"Resource ID: {environment.name}")
            if environment.create_time:
                print(f"Creation Date: {environment.create_time}")
            print(f"State: {environment.state.name}")
            print(f"UUID: {environment.uuid}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to list environments in project '{project_id}' "
            f"and location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_environments_list]