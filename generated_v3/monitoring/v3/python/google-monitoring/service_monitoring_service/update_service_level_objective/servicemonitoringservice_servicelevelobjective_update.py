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

# [START monitoring_v3_servicemonitoringservice_servicelevelobjective_update]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3
from google.protobuf import field_mask_pb2

client = monitoring_v3.ServiceMonitoringServiceClient()


def update_service_level_objective(
    project_id: str, service_id: str, service_level_objective_id: str
) -> None:
    """Updates a service level objective.

    Args:
        project_id: The ID of the Google Cloud project hosting the service level
            objective.
        service_id: The ID of the Service parent resource.
        service_level_objective_id: The ID of the ServiceLevelObjective to
            update.
    """
    slo_name = (
        f"projects/{project_id}/services/{service_id}/serviceLevelObjectives/"
        f"{service_level_objective_id}"
    )
    service_level_objective = monitoring_v3.ServiceLevelObjective(
        name=slo_name,
        display_name="Updated SLO Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])
    request = monitoring_v3.UpdateServiceLevelObjectiveRequest(
        service_level_objective=service_level_objective,
        update_mask=update_mask,
    )

    try:
        response = client.update_service_level_objective(request=request)
        print(f"Updated service level objective: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateServiceLevelObjective request failed for SLO "
            f"{service_level_objective_id} in service {service_id} and project "
            f"{project_id}: {e}",
            file=sys.stderr,
        )
# [END monitoring_v3_servicemonitoringservice_servicelevelobjective_update]