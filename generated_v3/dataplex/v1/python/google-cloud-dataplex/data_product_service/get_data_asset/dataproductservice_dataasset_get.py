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

# [START dataplex_v1_dataproductservice_dataasset_get]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataProductServiceClient()


def get_data_asset(
    location_id: str, data_product_id: str, data_asset_id: str, project_id: str
) -> None:
    """Retrieves a Dataplex data asset.

    Args:
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        data_product_id: ID of the DataProduct (for example, 'example-dataproduct-id').
        data_asset_id: ID of the DataAsset (for example, 'example-dataasset-id').
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataProducts/{data_product_id}/dataAssets/{data_asset_id}"

    request = dataplex_v1.GetDataAssetRequest(
        name=name,
    )

    try:
        response = client.get_data_asset(request=request)
        print(f"Retrieved data asset: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Resource: {response.resource}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get data asset project_id={project_id} "
            f"location_id={location_id} data_product_id={data_product_id} "
            f"data_asset_id={data_asset_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END dataplex_v1_dataproductservice_dataasset_get]