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

# [START dataplex_v1_dataproductservice_dataasset_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataProductServiceClient(transport="rest")


def delete_data_asset(
    location_id: str,
    data_product_id: str,
    data_asset_id: str,
    project_id: str,
) -> None:
    """Deletes a Dataplex data asset.

    Args:
        location_id: The Google Cloud region where the data product and data asset reside (for example, 'us-central1').
        data_product_id: The ID of the parent DataProduct containing the DataAsset.
        data_asset_id: The ID of the DataAsset to delete.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"dataProducts/{data_product_id}/dataAssets/{data_asset_id}"
    )

    try:
        operation = client.delete_data_asset(name=name)
        operation.result()
        print(f"Deleted data asset: {name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to delete data asset {data_asset_id} in project {project_id}, "
            f"location {location_id}, data product {data_product_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END dataplex_v1_dataproductservice_dataasset_delete]