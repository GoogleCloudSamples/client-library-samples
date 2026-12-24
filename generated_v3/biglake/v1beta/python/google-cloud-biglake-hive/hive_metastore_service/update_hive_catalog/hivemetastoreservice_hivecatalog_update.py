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

# [START biglake_v1beta_hivemetastoreservice_hivecatalog_update]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta
from google.protobuf import field_mask_pb2

client = biglake_hive_v1beta.HiveMetastoreServiceClient()


def update_hive_catalog(catalog_id: str, project_id: str) -> None:
    """Updates an existing Hive catalog.

    Args:
        catalog_id: The ID of the Hive catalog to update.
        project_id: The Google Cloud project ID.
    """
    hive_catalog = biglake_hive_v1beta.HiveCatalog(
        name=f"projects/{project_id}/catalogs/{catalog_id}",
        description="Updated catalog description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = biglake_hive_v1beta.UpdateHiveCatalogRequest(
        hive_catalog=hive_catalog,
        update_mask=update_mask,
    )

    try:
        response = client.update_hive_catalog(request=request)
        print(f"Catalog Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Location URI: {response.location_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: update_hive_catalog failed for project_id={project_id}, catalog_id={catalog_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1beta_hivemetastoreservice_hivecatalog_update]