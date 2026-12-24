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

# [START dataplex_v1_dataproductservice_dataasset_update]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1
from google.protobuf import field_mask_pb2

client = dataplex_v1.DataProductServiceClient(transport="rest")


def update_data_asset(project_id: str, location_id: str, data_product_id: str, data_asset_id: str) -> None:
    """Updates the labels of a data asset within a data product.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region/location ID.
        data_product_id: The ID of the parent data product.
        data_asset_id: The ID of the data asset to update.
    """
    data_asset = dataplex_v1.DataAsset(
        name=f"projects/{project_id}/locations/{location_id}/dataProducts/{data_product_id}/dataAssets/{data_asset_id}",
        labels={"env": "test"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        operation = client.update_data_asset(
            data_asset=data_asset,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated data asset: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update data asset {data_asset_id} in data product {data_product_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataproductservice_dataasset_update]