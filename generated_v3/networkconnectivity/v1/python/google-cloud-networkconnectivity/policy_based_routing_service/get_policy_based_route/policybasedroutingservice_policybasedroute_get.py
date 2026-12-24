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

# [START networkconnectivity_v1_policybasedroutingservice_policybasedroute_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1

client = networkconnectivity_v1.PolicyBasedRoutingServiceClient()


def get_policy_based_route(project_id: str, policy_based_route_id: str) -> None:
    """Retrieves details of an existing policy-based route.

    Args:
        project_id: The Google Cloud project ID.
        policy_based_route_id: The unique ID of the policy-based route to retrieve.
    """
    name = f"projects/{project_id}/locations/global/policyBasedRoutes/{policy_based_route_id}"

    request = networkconnectivity_v1.GetPolicyBasedRouteRequest(
        name=name,
    )

    try:
        response = client.get_policy_based_route(request=request)
        print(f"Retrieved policy-based route: {response.name}")
        print(f"Network: {response.network}")
        print(f"Priority: {response.priority}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: policy-based route not found for project_id={project_id}, "
            f"location=global, policy_based_route_id={policy_based_route_id}: {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get policy-based route for project_id={project_id}, "
            f"location=global, policy_based_route_id={policy_based_route_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1_policybasedroutingservice_policybasedroute_get]