// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START discoveryengine_v1alpha_sitesearchengineservice_uripatterndocumentdata_get]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// getUriPatternDocumentData retrieves URI pattern document data for a site search engine.
func getUriPatternDocumentData(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	siteSearchEngine := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s/siteSearchEngine", projectID, locationID, collectionID, dataStoreID)

	client, err := discoveryengine.NewSiteSearchEngineClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSiteSearchEngineClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.GetUriPatternDocumentDataRequest{
		SiteSearchEngine: siteSearchEngine,
	}

	resp, err := client.GetUriPatternDocumentData(ctx, req)
	if err != nil {
		return fmt.Errorf("GetUriPatternDocumentData: %w", err)
	}

	fmt.Fprintf(w, "Retrieved URI pattern document data: %v\n", resp.GetDocumentDataMap())
	return nil
}

// [END discoveryengine_v1alpha_sitesearchengineservice_uripatterndocumentdata_get]