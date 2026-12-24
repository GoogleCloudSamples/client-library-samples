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

# [START workstations_v1beta_workstations_workstationcluster_delete]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1beta

client = workstations_v1beta.WorkstationsClient()


def delete_workstation_cluster(
    project_id: str, location_id: str, workstation_cluster_id: str
) -> None:
    """Use the delete_workstation_cluster method

    Args:
        project_id: The Google Cloud project ID containing the workstation cluster.
        location_id: The Google Cloud region where the workstation cluster is located (for example, "us-central1").
        workstation_cluster_id: The ID of the workstation cluster to delete. This is a caller-specified identifier chosen when the cluster was created.
    """
    name = client.workstation_cluster_path(
        project_id, location_id, workstation_cluster_id
    )

    request = workstations_v1beta.DeleteWorkstationClusterRequest(
        name=name,
    )

    operation = None
    try:
        # DeleteWorkstationCluster is a long-running operation; wait for it to complete.
        operation = client.delete_workstation_cluster(request=request)
        response = operation.result()
        print(f"Deleted workstation cluster: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exception:
        if (
            operation is not None
            and operation.operation.done
            and not operation.operation.HasField("error")
            and not operation.operation.HasField("response")
        ):
            print(f"Deleted workstation cluster: {name}")
        else:
            print(
                f"error: failed to delete workstation cluster "
                f"(project_id={project_id}, location_id={location_id}, "
                f"workstation_cluster_id={workstation_cluster_id}): {exception}",
                file=sys.stderr,
            )
            raise
# [END workstations_v1beta_workstations_workstationcluster_delete]