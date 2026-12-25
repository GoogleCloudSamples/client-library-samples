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

# [START iap_v1_identityawareproxyoauthservice_identityawareproxyclient_create]
import sys

import google.api_core.exceptions
from google.cloud import iap_v1


def create_identity_aware_proxy_client(brand_id: str, project_id: str) -> None:
    """Creates an Identity-Aware Proxy (IAP) OAuth client.

    Args:
        brand_id: The server-generated ID of the OAuth brand, obtained from an existing brand in the project.
        project_id: The Google Cloud project ID that belongs to a Google Workspace organization.
    """
    client = iap_v1.IdentityAwareProxyOAuthServiceClient()

    parent = f"projects/{project_id}/brands/{brand_id}"
    identity_aware_proxy_client = iap_v1.IdentityAwareProxyClient(
        display_name="Sample IAP Client"
    )

    request = iap_v1.CreateIdentityAwareProxyClientRequest(
        parent=parent,
        identity_aware_proxy_client=identity_aware_proxy_client,
    )

    try:
        response = client.create_identity_aware_proxy_client(request=request)
        print(f"Created Identity-Aware Proxy client: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the resource does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent brand exists and the brand ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateIdentityAwareProxyClient request failed for brand {brand_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END iap_v1_identityawareproxyoauthservice_identityawareproxyclient_create]