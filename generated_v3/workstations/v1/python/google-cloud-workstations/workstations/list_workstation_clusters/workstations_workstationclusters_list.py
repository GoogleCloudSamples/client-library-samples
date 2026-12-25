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

# [START workstations_v1_workstations_workstationclusters_list]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1

client = workstations_v1.WorkstationsClient()


def list_workstation_clusters(project_id: str, location_id: str) -> None:
    """List workstation clusters in a Google Cloud project and region.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = workstations_v1.ListWorkstationClustersRequest(
        parent=parent,
    )

    try:
        response = client.list_workstation_clusters(request=request)
        for cluster in response:
            print(f"Workstation cluster name: {cluster.name}")
            print(f"Cluster reconciling: {cluster.reconciling}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list workstation clusters for project={project_id} location={location_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END workstations_v1_workstations_workstationclusters_list]