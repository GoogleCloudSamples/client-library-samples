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

# [START workstations_v1_workstations_workstationconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1
from google.protobuf import duration_pb2

client = workstations_v1.WorkstationsClient()


def create_workstation_config(
    workstation_config_id: str,
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
) -> None:
    """Creates a workstation configuration in a workstation cluster.

    Args:
        workstation_config_id: The caller-chosen ID for the workstation configuration (for example, 'example-config').
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the workstation cluster (for example, 'us-central1').
        workstation_cluster_id: The ID of the parent workstation cluster.
    """
    parent = client.workstation_cluster_path(
        project_id, location_id, workstation_cluster_id
    )

    gce_instance = workstations_v1.WorkstationConfig.Host.GceInstance(
        machine_type="e2-standard-4"
    )
    host = workstations_v1.WorkstationConfig.Host(gce_instance=gce_instance)
    workstation_config = workstations_v1.WorkstationConfig(
        idle_timeout=duration_pb2.Duration(seconds=1200),
        host=host,
    )

    try:
        operation = client.create_workstation_config(
            parent=parent,
            workstation_config=workstation_config,
            workstation_config_id=workstation_config_id,
        )
        response = operation.result()
        print(f"Created workstation configuration: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create workstation configuration "
            f"(project_id={project_id}, location_id={location_id}, "
            f"workstation_cluster_id={workstation_cluster_id}, "
            f"workstation_config_id={workstation_config_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END workstations_v1_workstations_workstationconfig_create]