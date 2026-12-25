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

# [START dataplex_v1_dataproductservice_dataproduct_get]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataProductServiceClient()


def get_data_product(location_id: str, data_product_id: str, project_id: str) -> None:
    """Retrieves a Dataplex data product.

    Args:
        location_id: The Google Cloud region where the data product resides.
        data_product_id: Identifier of the data product to retrieve.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/dataProducts/{data_product_id}"
    )

    request = dataplex_v1.GetDataProductRequest(
        name=name,
    )

    try:
        response = client.get_data_product(request=request)
        print(f"Display Name: {response.display_name}")
        print(f"Name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get data product {data_product_id} in project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataproductservice_dataproduct_get]