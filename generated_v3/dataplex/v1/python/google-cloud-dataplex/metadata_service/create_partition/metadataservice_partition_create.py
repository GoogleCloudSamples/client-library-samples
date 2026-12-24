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

# [START dataplex_v1_metadataservice_partition_create]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.MetadataServiceClient()


def create_partition(
    location_id: str, lake_id: str, zone_id: str, entity_id: str, project_id: str
) -> None:
    """Creates a metadata partition for an entity in Dataplex.

    Args:
        location_id: The Google Cloud region where the Dataplex lake is located.
        lake_id: The ID of the Dataplex lake.
        zone_id: The ID of the Dataplex zone.
        entity_id: The ID of the parent Dataplex metadata entity.
        project_id: The Google Cloud project ID.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}/"
        f"zones/{zone_id}/entities/{entity_id}"
    )

    partition = dataplex_v1.Partition(
        values=["2023", "01"],
        location="gs://example-bucket/data/year=2023/month=01",
    )

    try:
        response = client.create_partition(
            parent=parent,
            partition=partition,
        )
        print(f"Partition created successfully: {response.name}")
        print(f"Storage location: {response.location}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create partition for project={project_id} "
            f"location={location_id} lake={lake_id} zone={zone_id} "
            f"entity={entity_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_metadataservice_partition_create]