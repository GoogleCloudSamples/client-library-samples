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

// [START generativelanguage_v1alpha_cacheservice_cachedcontent_delete]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1alpha"
	"cloud.google.com/go/ai/generativelanguage/apiv1alpha/generativelanguagepb"
)

// deleteCachedContent deletes a cached content resource.
func deleteCachedContent(ctx context.Context, w io.Writer, cachedContentID string) error {
	name := fmt.Sprintf("cachedContents/%s", cachedContentID)

	client, err := generativelanguage.NewCacheClient(ctx)
	if err != nil {
		return fmt.Errorf("creating cache client: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.DeleteCachedContentRequest{
		Name: name,
	}

	if err := client.DeleteCachedContent(ctx, req); err != nil {
		return fmt.Errorf("deleting cached content %q: %w", cachedContentID, err)
	}

	fmt.Fprintf(w, "Deleted cached content: %s\n", name)
	return nil
}

// [END generativelanguage_v1alpha_cacheservice_cachedcontent_delete]