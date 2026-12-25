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

# [START dataplex_v1_dataproductservice_dataproducts_list]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataProductServiceClient()


def list_data_products(location_id: str, project_id: str) -> None:
    """Lists data products in a specified project and location.

    Args:
        location_id: The Google Cloud location or region (for example,
            'us-central1', or '-' to list across all locations).
        project_id: The target Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = dataplex_v1.ListDataProductsRequest(
        parent=parent,
    )

    try:
        response = client.list_data_products(request=request)
        for data_product in response:
            print(f"Name: {data_product.name}")
            print(f"Display Name: {data_product.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: list_data_products failed for project_id={project_id}, "
            f"location_id={location_id}: {e.message}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataproductservice_dataproducts_list]