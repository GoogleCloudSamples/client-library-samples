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

# [START dataplex_v1_dataproductservice_dataproduct_update]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1
from google.protobuf import field_mask_pb2

client = dataplex_v1.DataProductServiceClient(transport="rest")


def update_data_product(
    project_id: str, location_id: str, data_product_id: str
) -> None:
    """Updates an existing data product in Dataplex.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataplex location ID (for example, "us-central1").
        data_product_id: The identifier of the data product to update.
    """
    data_product = dataplex_v1.DataProduct(
        name=f"projects/{project_id}/locations/{location_id}/dataProducts/{data_product_id}",
        description="Updated description for the data product",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_data_product(
            data_product=data_product,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated data product: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update data product {data_product_id} in "
            f"projects/{project_id}/locations/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataproductservice_dataproduct_update]