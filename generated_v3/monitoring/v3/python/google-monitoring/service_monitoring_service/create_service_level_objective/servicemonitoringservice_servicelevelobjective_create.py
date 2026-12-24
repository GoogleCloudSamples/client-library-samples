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

# [START monitoring_v3_servicemonitoringservice_servicelevelobjective_create]
import sys

import google.api_core.exceptions
from google.cloud import monitoring_v3
from google.protobuf import duration_pb2

client = monitoring_v3.ServiceMonitoringServiceClient()


def create_service_level_objective(service_id: str, service_level_objective_id: str, project_id: str) -> None:
    """Use the create_service_level_objective method.

    Args:
        service_id: The identifier of the parent Service (for example, 'example-service').
        service_level_objective_id: Optional caller-specified identifier for the ServiceLevelObjective. If omitted, the service generates one.
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/services/{service_id}"
    service_level_objective = monitoring_v3.ServiceLevelObjective(
        display_name="99% Availability SLO",
        goal=0.99,
        rolling_period=duration_pb2.Duration(seconds=86400),
        service_level_indicator=monitoring_v3.ServiceLevelIndicator(
            basic_sli=monitoring_v3.BasicSli(
                availability=monitoring_v3.BasicSli.AvailabilityCriteria()
            )
        ),
    )
    request = monitoring_v3.CreateServiceLevelObjectiveRequest(
        parent=parent,
        service_level_objective=service_level_objective,
        service_level_objective_id=service_level_objective_id,
    )

    try:
        response = client.create_service_level_objective(request=request)
        print(f"Created Service Level Objective: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Goal: {response.goal}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create ServiceLevelObjective (project_id={project_id}, service_id={service_id}, service_level_objective_id={service_level_objective_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END monitoring_v3_servicemonitoringservice_servicelevelobjective_create]