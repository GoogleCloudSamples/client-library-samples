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

# [START discoveryengine_v1alpha_samplequeryservice_samplequery_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha
from google.protobuf import field_mask_pb2


def update_sample_query(
    project_id: str,
    location_id: str,
    sample_query_set_id: str,
    sample_query_id: str,
) -> None:
    """Updates an existing sample query in Discovery Engine.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        sample_query_set_id: The ID of the parent SampleQuerySet.
        sample_query_id: The ID of the SampleQuery to update.
    """
    client = discoveryengine_v1alpha.SampleQueryServiceClient()

    sample_query = discoveryengine_v1alpha.SampleQuery(
        name=(
            f"projects/{project_id}/locations/{location_id}"
            f"/sampleQuerySets/{sample_query_set_id}/sampleQueries/{sample_query_id}"
        ),
        query_entry=discoveryengine_v1alpha.SampleQuery.QueryEntry(
            query="updated search query",
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["query_entry"])

    request = discoveryengine_v1alpha.UpdateSampleQueryRequest(
        sample_query=sample_query,
        update_mask=update_mask,
    )

    try:
        response = client.update_sample_query(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Query: {response.query_entry.query}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update sample query (project_id={project_id}, "
            f"location_id={location_id}, sample_query_set_id={sample_query_set_id}, "
            f"sample_query_id={sample_query_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_samplequeryservice_samplequery_update]