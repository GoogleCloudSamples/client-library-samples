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

# [START biglake_v1beta_hivemetastoreservice_hivecatalog_create]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta


def create_hive_catalog(
    hive_catalog_id: str, project_id: str, bucket_name: str
) -> None:
    """Creates a Hive catalog in BigLake Metastore.

    Args:
        hive_catalog_id: A caller-chosen ID for the Hive catalog that forms
            the final component of the catalog resource name.
        project_id: The Google Cloud project ID where the catalog is created.
        bucket_name: The Cloud Storage bucket name for the catalog location.
    """
    client = biglake_hive_v1beta.HiveMetastoreServiceClient()

    hive_catalog = biglake_hive_v1beta.HiveCatalog(
        description="Example Hive Catalog",
        location_uri=f"gs://{bucket_name}/catalog-dir",
    )
    primary_location = "us-central1"
    parent = f"projects/{project_id}"

    request = biglake_hive_v1beta.CreateHiveCatalogRequest(
        parent=parent,
        hive_catalog_id=hive_catalog_id,
        hive_catalog=hive_catalog,
        primary_location=primary_location,
    )

    try:
        response = client.create_hive_catalog(request=request)
        print(f"Created Hive catalog: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Location URI: {response.location_uri}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create Hive catalog {hive_catalog_id} in "
            f"project {project_id} with bucket {bucket_name}: {e}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1beta_hivemetastoreservice_hivecatalog_create]