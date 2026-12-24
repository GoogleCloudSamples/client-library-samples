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

# [START dataplex_v1_dataplexservice_asset_create]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1


def create_asset(
    location_id: str,
    lake_id: str,
    zone_id: str,
    asset_id: str,
    project_id: str,
) -> None:
    """Creates an asset within a Dataplex zone.

    Args:
        location_id: The Google Cloud region where the Lake and Zone reside (for
          example, 'us-central1').
        lake_id: The ID of the parent Dataplex Lake.
        zone_id: The ID of the parent Dataplex Zone.
        asset_id: The identifier for the Asset. Must contain only lowercase
          letters, numbers, and hyphens, start with a letter, end with a letter
          or number, and be 1-63 characters.
        project_id: The Google Cloud project ID.
    """
    client = dataplex_v1.DataplexServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}/zones/"
        f"{zone_id}"
    )

    asset = dataplex_v1.Asset(
        display_name="Example Storage Bucket Asset",
        resource_spec=dataplex_v1.Asset.ResourceSpec(
            type_=dataplex_v1.Asset.ResourceSpec.Type.STORAGE_BUCKET,
            name=f"projects/{project_id}/buckets/{asset_id}",
        ),
    )

    try:
        operation = client.create_asset(
            parent=parent,
            asset_id=asset_id,
            asset=asset,
        )
        response = operation.result()
        print(f"Created asset: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create asset {asset_id} in {parent}: {error}",
            file=sys.stderr,
        )
        raise


# [END dataplex_v1_dataplexservice_asset_create]