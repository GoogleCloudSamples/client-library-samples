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

# [START dataplex_v1_metadataservice_entity_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.MetadataServiceClient()


def delete_entity(
    location_id: str,
    lake_id: str,
    zone_id: str,
    entity_id: str,
    project_id: str,
) -> None:
    """Deletes a metadata entity from a Dataplex zone.

    Args:
        location_id: The Google Cloud region where the Dataplex lake is located
          (for example, 'us-central1').
        lake_id: The identifier of the Dataplex lake (for example,
          'example-lake').
        zone_id: The identifier of the Dataplex zone containing the entity (for
          example, 'example-zone').
        entity_id: The identifier of the metadata entity to delete (for
          example, 'example-entity').
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}"
        f"/zones/{zone_id}/entities/{entity_id}"
    )

    try:
        # Retrieve the entity to obtain the current etag required for deletion
        entity = client.get_entity(name=name)
        etag = entity.etag

        request = dataplex_v1.DeleteEntityRequest(
            name=name,
            etag=etag,
        )
        client.delete_entity(request=request)
        print(f"Deleted entity: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete entity project_id={project_id} "
            f"location={location_id} lake_id={lake_id} zone_id={zone_id} "
            f"entity_id={entity_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END dataplex_v1_metadataservice_entity_delete]