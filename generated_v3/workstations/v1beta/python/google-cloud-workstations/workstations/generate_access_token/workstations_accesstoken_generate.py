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

# [START workstations_v1beta_workstations_generate_access_token]
import sys

import google.api_core.exceptions
from google.cloud import workstations_v1beta

client = workstations_v1beta.WorkstationsClient()


def generate_access_token(
    project_id: str,
    location_id: str,
    workstation_cluster_id: str,
    workstation_config_id: str,
    workstation_id: str,
) -> None:
    """Generate an access token for an existing Cloud Workstation.

    Args:
        project_id: The Google Cloud project ID containing the workstation.
        location_id: The Google Cloud region where the workstation cluster is located (for example, 'us-central1').
        workstation_cluster_id: The caller-specified identifier of the existing workstation cluster.
        workstation_config_id: The caller-specified identifier of the existing workstation configuration.
        workstation_id: The caller-specified identifier of the existing workstation for which the access token is generated.
    """
    workstation = (
        f"projects/{project_id}/locations/{location_id}/"
        f"workstationClusters/{workstation_cluster_id}/"
        f"workstationConfigs/{workstation_config_id}/"
        f"workstations/{workstation_id}"
    )

    request = workstations_v1beta.GenerateAccessTokenRequest(
        workstation=workstation,
    )

    try:
        response = client.generate_access_token(request=request)
        print(f"Generated access token expiring at {response.expire_time}.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to generate access token for project={project_id} "
            f"location={location_id} cluster={workstation_cluster_id} "
            f"config={workstation_config_id} workstation={workstation_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END workstations_v1beta_workstations_generate_access_token]