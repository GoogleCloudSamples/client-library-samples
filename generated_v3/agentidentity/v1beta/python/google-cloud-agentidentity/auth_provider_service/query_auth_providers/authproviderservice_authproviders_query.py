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

# [START agentidentity_v1beta_authproviderservice_query_auth_providers]
import sys

import google.api_core.exceptions
from google.cloud import agentidentity_v1beta

client = agentidentity_v1beta.AuthProviderServiceClient()


def query_auth_providers(project_id: str, location_id: str, workload_id: str) -> None:
    """Queries auth providers for a workload in a given location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location.
        workload_id: The workload identifier to query auth providers for.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = agentidentity_v1beta.QueryAuthProvidersRequest(
        parent=parent,
        workload_id=workload_id,
    )

    try:
        response = client.query_auth_providers(request=request)
        found = False
        for auth_provider in response:
            print(f"Auth provider: {auth_provider.name}")
            found = True
        if not found:
            print(f"No auth providers found for workload: {workload_id}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the location ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: QueryAuthProviders request failed for workload {workload_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END agentidentity_v1beta_authproviderservice_query_auth_providers]