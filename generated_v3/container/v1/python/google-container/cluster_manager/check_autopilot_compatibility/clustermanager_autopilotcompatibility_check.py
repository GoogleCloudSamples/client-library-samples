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

# [START container_v1_clustermanager_check_autopilot_compatibility]
import sys

import google.api_core.exceptions
from google.cloud import container_v1


def check_autopilot_compatibility(
    project_id: str, location_id: str, cluster_id: str
) -> None:
    """Checks whether an existing cluster is compatible with GKE Autopilot mode.

    Args:
        project_id: Google Cloud project ID hosting the target cluster.
        location_id: Google Cloud region or zone where the cluster is provisioned.
        cluster_id: Name of the existing GKE cluster to evaluate.
    """
    client = container_v1.ClusterManagerClient()

    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    request = container_v1.CheckAutopilotCompatibilityRequest(name=name)

    try:
        response = client.check_autopilot_compatibility(request=request)
        print(f"Autopilot compatibility check completed for cluster: {name}")
        if response.summary:
            print(f"Summary: {response.summary}")

        if response.issues:
            print(f"Detected {len(response.issues)} incompatibility issue(s):")
            for issue in response.issues:
                print(f"- {issue.constraint_type}: {issue.description}")
        else:
            print("Cluster is fully compatible with Autopilot mode.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to check autopilot compatibility for project={project_id} "
            f"location={location_id} cluster={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END container_v1_clustermanager_check_autopilot_compatibility]