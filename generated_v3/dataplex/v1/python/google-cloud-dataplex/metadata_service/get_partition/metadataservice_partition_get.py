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

# [START dataplex_v1_metadataservice_partition_get]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.MetadataServiceClient()


def get_partition(
    location_id: str,
    lake_id: str,
    zone_id: str,
    entity_id: str,
    partition_id: str,
    project_id: str,
) -> None:
    """Retrieves a metadata partition from a Dataplex entity.

    Args:
        location_id: The Google Cloud region where the Dataplex resources are located (for example, 'us-central1').
        lake_id: The ID of the existing Dataplex lake.
        zone_id: The ID of the Dataplex zone containing the entity.
        entity_id: The ID of the metadata entity containing the partition.
        partition_id: The partition identifier, representing the ordered sequence of partition values (for example, 'dt=2023-10-31' or '2023/10').
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}/"
        f"zones/{zone_id}/entities/{entity_id}/partitions/{partition_id}"
    )

    request = dataplex_v1.GetPartitionRequest(name=name)

    try:
        response = client.get_partition(request=request)
        print(f"Partition location: {response.location}")
        print(f"Partition name: {response.name}")
        print(f"Partition values: {list(response.values)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get partition {partition_id} for entity {entity_id} "
            f"in zone {zone_id}, lake {lake_id}, location {location_id}, "
            f"project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_metadataservice_partition_get]