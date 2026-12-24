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

# [START dataplex_v1_catalogservice_aspecttype_create]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1


def create_aspect_type(location_id: str, aspect_type_id: str, project_id: str) -> None:
    """Creates an AspectType in Dataplex Catalog.

    Args:
        location_id: The Google Cloud region where the AspectType is created (for example, 'us-central1').
        aspect_type_id: Caller-chosen identifier for the new AspectType. Must start with a letter and contain only lowercase letters, numbers, and hyphens.
        project_id: The Google Cloud project ID.
    """
    client = dataplex_v1.CatalogServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    field = dataplex_v1.AspectType.MetadataTemplate(
        index=1,
        name="field1",
        type="string",
    )
    metadata_template = dataplex_v1.AspectType.MetadataTemplate(
        name=aspect_type_id,
        type="record",
        record_fields=[field],
    )
    aspect_type = dataplex_v1.AspectType(
        description="Example aspect type description",
        display_name="Example Aspect Type",
        metadata_template=metadata_template,
    )

    try:
        operation = client.create_aspect_type(
            parent=parent,
            aspect_type_id=aspect_type_id,
            aspect_type=aspect_type,
        )
        response = operation.result()
        print(f"Created aspect type: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Choose an identifier that does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent project and location exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateAspectType request failed for aspect type {aspect_type_id} "
            f"in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dataplex_v1_catalogservice_aspecttype_create]