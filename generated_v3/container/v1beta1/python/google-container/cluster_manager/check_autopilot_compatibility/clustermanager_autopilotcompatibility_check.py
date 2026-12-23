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

# [START container_v1beta1_clustermanager_check_autopilot_compatibility]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1


def check_autopilot_compatibility(
    project_id: str, location_id: str, cluster_id: str
) -> None:
    """Checks the compatibility of an existing cluster with GKE Autopilot.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone of the cluster (for
          example, 'us-central1' or 'us-central1-a').
        cluster_id: The identifier of the cluster to check for Autopilot
          compatibility.
    """
    client = container_v1beta1.ClusterManagerClient()

    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    request = container_v1beta1.CheckAutopilotCompatibilityRequest(name=name)

    try:
        response = client.check_autopilot_compatibility(request=request)
        print(f"Evaluated Autopilot compatibility for cluster: {name}")

        if response.issues:
            print(f"Identified {len(response.issues)} compatibility issue(s):")
            for issue in response.issues:
                print(f"- {issue.constraint_type}: {issue.description}")
        else:
            print("Cluster is fully compatible with GKE Autopilot.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to check Autopilot compatibility for "
            f"project_id={project_id}, location_id={location_id}, "
            f"cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END container_v1beta1_clustermanager_check_autopilot_compatibility]