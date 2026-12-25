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

# [START networkconnectivity_v1beta_policybasedroutingservice_policybasedroute_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta

client = networkconnectivity_v1beta.PolicyBasedRoutingServiceClient()


def get_policy_based_route(project_id: str, policy_based_route_id: str) -> None:
    """Retrieves a policy-based route resource.

    Args:
        project_id: The Google Cloud project ID.
        policy_based_route_id: The ID of the policy-based route to retrieve. Sourced from an existing caller-chosen route identifier.
    """
    name = f"projects/{project_id}/locations/global/policyBasedRoutes/{policy_based_route_id}"

    try:
        response = client.get_policy_based_route(name=name)
        print(f"Retrieved policy-based route: {response.name}")
        print(f"Network: {response.network}")
        print(f"Priority: {response.priority}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve policy-based route {policy_based_route_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1beta_policybasedroutingservice_policybasedroute_get]