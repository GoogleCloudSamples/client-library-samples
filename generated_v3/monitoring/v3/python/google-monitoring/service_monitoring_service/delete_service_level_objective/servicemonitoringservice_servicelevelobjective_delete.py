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

# [START monitoring_v3_servicemonitoringservice_servicelevelobjective_delete]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3

client = monitoring_v3.ServiceMonitoringServiceClient()


def delete_service_level_objective(
    service_id: str, project_id: str, service_level_objective_id: str
) -> None:
    """Delete a service level objective from a service.

    Args:
        service_id: The ID of the Service containing the ServiceLevelObjective.
        project_id: The Google Cloud project ID.
        service_level_objective_id: The ID of the ServiceLevelObjective to delete.
    """
    name = (
        f"projects/{project_id}/services/{service_id}/"
        f"serviceLevelObjectives/{service_level_objective_id}"
    )

    try:
        client.delete_service_level_objective(name=name)
        print(f"Deleted Service Level Objective: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the service level objective exists and the identifier is correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: DeleteServiceLevelObjective request failed for objective "
            f"{service_level_objective_id} in service {service_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END monitoring_v3_servicemonitoringservice_servicelevelobjective_delete]