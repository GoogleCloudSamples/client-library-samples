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

# [START biglake_v1_icebergcatalogservice_icebergcatalog_create]
import sys

import google.api_core.exceptions
from google.cloud import biglake_v1

client = biglake_v1.IcebergCatalogServiceClient()


def create_iceberg_catalog(
    project_id: str, iceberg_catalog_id: str, default_location_uri: str
) -> None:
    """Creates a BigLake Iceberg catalog.

    Args:
        project_id: The Google Cloud project ID that hosts the catalog.
        iceberg_catalog_id: The caller-chosen identifier for the catalog using
          lowercase letters, numbers, and hyphens, starting with a letter.
        default_location_uri: The Cloud Storage URI (gs://bucket) serving as
          the default storage location for catalog data and metadata.
    """
    parent = f"projects/{project_id}"
    iceberg_catalog = biglake_v1.IcebergCatalog(
        catalog_type=biglake_v1.IcebergCatalog.CatalogType.CATALOG_TYPE_BIGLAKE,
        default_location=default_location_uri,
    )

    try:
        response = client.create_iceberg_catalog(
            parent=parent,
            iceberg_catalog=iceberg_catalog,
            iceberg_catalog_id=iceberg_catalog_id,
        )
        print(f"Created Iceberg catalog: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            "Error: Verify that the catalog identifier is unique and does not already exist: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateIcebergCatalog request failed for catalog {iceberg_catalog_id} in project {project_id}: "
            f"{e}",
            file=sys.stderr,
        )
# [END biglake_v1_icebergcatalogservice_icebergcatalog_create]