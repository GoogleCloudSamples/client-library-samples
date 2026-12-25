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

# [START monitoring_v3_servicemonitoringservice_servicelevelobjectives_list]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3

client = monitoring_v3.ServiceMonitoringServiceClient()


def list_service_level_objectives(service_id: str, project_id: str) -> None:
    """Lists service level objectives for a designated service in Cloud Monitoring.

    Args:
        service_id: The ID of the parent Service whose SLOs are listed (for example, 'example-service').
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/services/{service_id}"

    request = monitoring_v3.ListServiceLevelObjectivesRequest(
        parent=parent,
    )

    try:
        response = client.list_service_level_objectives(request=request)
        for slo in response:
            print(f"Name: {slo.name}")
            print(f"Display Name: {slo.display_name}")
            print(f"Goal: {slo.goal}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list service level objectives for project_id={project_id} service_id={service_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END monitoring_v3_servicemonitoringservice_servicelevelobjectives_list]