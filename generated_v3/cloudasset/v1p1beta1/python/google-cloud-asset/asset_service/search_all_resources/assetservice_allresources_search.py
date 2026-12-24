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

# [START cloudasset_v1p1beta1_assetservice_allresources_search]
import sys

import google.api_core.exceptions
from google.cloud import asset_v1p1beta1


def search_all_resources(project_id: str) -> None:
    """Searches cloud resources within a project scope.

    Args:
        project_id: The Google Cloud project ID to scope the resource search.
    """
    client = asset_v1p1beta1.AssetServiceClient()

    scope = f"projects/{project_id}"

    request = asset_v1p1beta1.SearchAllResourcesRequest(
        scope=scope,
    )

    try:
        response = client.search_all_resources(request=request)
        for i, resource in enumerate(response):
            print(f"Resource: {resource.name} ({resource.asset_type})")
            if i >= 9:
                break
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check that the search parameters and scope format are valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Check that permissions are granted for the target resource: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SearchAllResources request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudasset_v1p1beta1_assetservice_allresources_search]