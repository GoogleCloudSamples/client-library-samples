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

# [START dataplex_v1_dataproductservice_dataasset_create]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataProductServiceClient()


def create_data_asset(
    location_id: str,
    data_product_id: str,
    data_asset_id: str,
    project_id: str,
) -> None:
    """Creates a data asset under a parent data product.

    Args:
        location_id: The Google Cloud region where the parent DataProduct resides (for example, 'us-central1').
        data_product_id: The ID of the parent DataProduct.
        data_asset_id: The caller-specified ID to assign to the DataAsset. Must conform to RFC-1034 (1-63 characters, lowercase letters, numbers, or hyphens, starting with a letter and ending with a letter or digit).
        project_id: The Google Cloud project ID.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/dataProducts/{data_product_id}"
    )
    data_asset = dataplex_v1.DataAsset(
        resource=f"//bigquery.googleapis.com/projects/{project_id}/datasets/example_dataset"
    )

    try:
        operation = client.create_data_asset(
            parent=parent,
            data_asset_id=data_asset_id,
            data_asset=data_asset,
        )
        response = operation.result()
        print(f"Successfully created data asset: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create data asset {data_asset_id} in {parent}: {exc}",
            file=sys.stderr,
        )
        raise


# [END dataplex_v1_dataproductservice_dataasset_create]