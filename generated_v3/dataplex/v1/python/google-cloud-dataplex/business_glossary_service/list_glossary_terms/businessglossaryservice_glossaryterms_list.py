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

# [START dataplex_v1_businessglossaryservice_glossaryterms_list]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.BusinessGlossaryServiceClient()


def list_glossary_terms(location_id: str, glossary_id: str, project_id: str) -> None:
    """Lists glossary terms in a Dataplex glossary.

    Args:
        location_id: The Google Cloud region where the Glossary is located (for example, 'us-central1').
        glossary_id: The ID of the parent Glossary.
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/glossaries/{glossary_id}"

    request = dataplex_v1.ListGlossaryTermsRequest(
        parent=parent,
    )

    try:
        response = client.list_glossary_terms(request=request)
        for term in response:
            print(f"Term Name: {term.name}")
            print(f"Display Name: {term.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list glossary terms for project={project_id} "
            f"location={location_id} glossary={glossary_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_businessglossaryservice_glossaryterms_list]