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

# [START dataplex_v1_metadataservice_entity_create]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.MetadataServiceClient()


def create_entity(
    location_id: str, lake_id: str, zone_id: str, project_id: str
) -> None:
    """Create a metadata entity in a Dataplex zone.

    Args:
        location_id: The Google Cloud region where the Dataplex lake and zone
            are located (for example, 'us-central1').
        lake_id: The ID of the Dataplex lake.
        zone_id: The ID of the Dataplex zone.
        project_id: The Google Cloud project ID.
    """
    entity = dataplex_v1.Entity(
        id="example_entity",
        type_=dataplex_v1.Entity.Type.TABLE,
        asset="example-asset",
        data_path=f"gs://{project_id}-dataplex-example/path/to/data",
        system=dataplex_v1.StorageSystem.CLOUD_STORAGE,
        format_=dataplex_v1.StorageFormat(mime_type="text/csv"),
        schema=dataplex_v1.Schema(user_managed=True),
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/lakes/{lake_id}/zones/{zone_id}"
    )

    try:
        response = client.create_entity(parent=parent, entity=entity)
        print(f"Entity ID: {response.id}")
        print(f"Name: {response.name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(f"Asset: {response.asset}")
        print(f"Data Path: {response.data_path}")
        print(f"Type: {response.type_.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create entity in project={project_id}, "
            f"location={location_id}, lake={lake_id}, zone={zone_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_metadataservice_entity_create]